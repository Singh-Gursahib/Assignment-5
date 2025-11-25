import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class ID3 {

    // Inner class to represent a single record (row) in the dataset
    static class Record {
        Map<String, String> attributes;
        String label;

        public Record(Map<String, String> attributes, String label) {
            this.attributes = attributes;
            this.label = label;
        }
    }

    // Inner class to represent a node in the decision tree
    static class Node {
        String attribute; // The attribute this node splits on (null for leaf)
        String label;     // The classification label (null for internal nodes)
        Map<String, Node> children; // Children nodes mapped by attribute value

        public Node() {
            this.children = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        String csvFile = "Part 2/dataset.csv";
        List<Record> records = readCSV(csvFile);
        
        if (records == null || records.isEmpty()) {
            System.out.println("Error: No records found in " + csvFile);
            return;
        }

        // Extract attribute names from the first record
        List<String> attributes = new ArrayList<>(records.get(0).attributes.keySet());
        
        Node root = buildTree(records, attributes);
        
        System.out.println("Decision Tree Structure:");
        printTree(root, "");
    }

    // Reads the CSV file and converts it into a list of Records
    private static List<Record> readCSV(String filename) {
        List<Record> records = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();
            if (line == null) return null;

            String[] headers = line.split(",");
            int labelIndex = headers.length - 1; // Assuming last column is the label

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Map<String, String> attributes = new HashMap<>();
                for (int i = 0; i < labelIndex; i++) {
                    attributes.put(headers[i].trim(), values[i].trim());
                }
                String label = values[labelIndex].trim();
                records.add(new Record(attributes, label));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return records;
    }

    // Calculates the entropy of a set of records
    private static double calculateEntropy(List<Record> records) {
        if (records.isEmpty()) return 0.0;

        Map<String, Integer> labelCounts = new HashMap<>();
        for (Record r : records) {
            labelCounts.put(r.label, labelCounts.getOrDefault(r.label, 0) + 1);
        }

        double entropy = 0.0;
        int total = records.size();
        for (int count : labelCounts.values()) {
            double probability = (double) count / total;
            entropy -= probability * (Math.log(probability) / Math.log(2));
        }
        return entropy;
    }

    // Calculates Information Gain for a specific attribute
    private static double calculateInformationGain(List<Record> records, String attribute) {
        double totalEntropy = calculateEntropy(records);
        
        Map<String, List<Record>> splitRecords = new HashMap<>();
        for (Record r : records) {
            String value = r.attributes.get(attribute);
            splitRecords.putIfAbsent(value, new ArrayList<>());
            splitRecords.get(value).add(r);
        }

        double weightedEntropy = 0.0;
        int total = records.size();
        for (List<Record> subset : splitRecords.values()) {
            double probability = (double) subset.size() / total;
            weightedEntropy += probability * calculateEntropy(subset);
        }

        return totalEntropy - weightedEntropy;
    }

    // Recursive function to build the decision tree
    private static Node buildTree(List<Record> records, List<String> attributes) {
        Node node = new Node();

        // Base Case 0: Empty records
        if (records.isEmpty()) {
            return node;
        }

        // Base Case 1: All records have the same label
        String firstLabel = records.get(0).label;
        boolean allSame = true;
        for (Record r : records) {
            if (!r.label.equals(firstLabel)) {
                allSame = false;
                break;
            }
        }
        if (allSame) {
            node.label = firstLabel;
            return node;
        }

        // Base Case 2: No more attributes to split on
        if (attributes.isEmpty()) {
            node.label = getMajorityLabel(records);
            return node;
        }

        // Find the best attribute to split on
        String bestAttribute = null;
        double maxGain = -1.0;

        for (String attr : attributes) {
            double gain = calculateInformationGain(records, attr);
            if (gain > maxGain) {
                maxGain = gain;
                bestAttribute = attr;
            }
        }
        
        // If no gain, return majority (shouldn't happen with proper ID3 unless inconsistent data)
        if (bestAttribute == null) {
             node.label = getMajorityLabel(records);
             return node;
        }

        node.attribute = bestAttribute;
        List<String> remainingAttributes = new ArrayList<>(attributes);
        remainingAttributes.remove(bestAttribute);

        // Split records based on the best attribute
        Map<String, List<Record>> splitRecords = new HashMap<>();
        for (Record r : records) {
            String value = r.attributes.get(bestAttribute);
            splitRecords.putIfAbsent(value, new ArrayList<>());
            splitRecords.get(value).add(r);
        }

        // Create children nodes
        for (Map.Entry<String, List<Record>> entry : splitRecords.entrySet()) {
            node.children.put(entry.getKey(), buildTree(entry.getValue(), remainingAttributes));
        }

        return node;
    }

    // Helper to get the majority label
    private static String getMajorityLabel(List<Record> records) {
        Map<String, Integer> labelCounts = new HashMap<>();
        for (Record r : records) {
            labelCounts.put(r.label, labelCounts.getOrDefault(r.label, 0) + 1);
        }
        
        String majority = null;
        int maxCount = -1;
        for (Map.Entry<String, Integer> entry : labelCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                majority = entry.getKey();
            }
        }
        return majority;
    }

    // Prints the tree structure
    private static void printTree(Node node, String indent) {
        if (node.label != null) {
            System.out.println(indent + "-> " + node.label);
            return;
        }

        System.out.println(indent + "[" + node.attribute + "]");
        for (Map.Entry<String, Node> entry : node.children.entrySet()) {
            System.out.println(indent + "  " + entry.getKey() + ":");
            printTree(entry.getValue(), indent + "    ");
        }
    }
}
