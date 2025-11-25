import java.util.Arrays;

public class Perceptron {

    public static void main(String[] args) {
        Forward_Propagation fp = new Forward_Propagation();
        Train_Test tt = new Train_Test();
        tt.trainAndTest(fp);
    }

    // Class to handle initialization and forward propagation data
    public static class Forward_Propagation {
        // Inputs: 4 instances, 3 sensors each
        double[][] inputs = new double[][]{
            {0, 0, 1}, // Instance 1: Off, Off, On
            {1, 1, 1}, // Instance 2: On, On, On
            {1, 0, 1}, // Instance 3: On, Off, On
            {0, 1, 1}  // Instance 4: Off, On, On
        };

        // Outputs: 4 instances, 1 output each (0=Fake, 1=Real)
        double[][] outputs = new double[][]{
            {0}, // Instance 1: Fake
            {1}, // Instance 2: Real
            {1}, // Instance 3: Real
            {0}  // Instance 4: Fake
        };

        double[] weights = new double[3];
        double bias;

        public Forward_Propagation() {
            // Initialize weights and bias randomly
            for (int i = 0; i < weights.length; i++) {
                weights[i] = Math.random();
            }
            bias = Math.random();
            
            System.out.println("Initial Weights: " + Arrays.toString(weights));
            System.out.println("Initial Bias: " + bias);
        }
    }

    // Class to handle training and testing
    public static class Train_Test {
        
        // Sigmoid activation function
        private double sigmoid(double x) {
            return 1 / (1 + Math.exp(-x));
        }

        // Derivative of sigmoid function
        private double sigmoidDerivative(double output) {
            return output * (1 - output);
        }

        public void trainAndTest(Forward_Propagation fp) {
            int epochs = 1000;
            double learningRate = 0.1;
            double totalError = 0.0;

            System.out.println("\nTraining for " + epochs + " epochs...");

            for (int epoch = 0; epoch < epochs; epoch++) {
                totalError = 0.0;
                for (int i = 0; i < fp.inputs.length; i++) {
                    // 1. Forward Propagation
                    double weightedSum = fp.bias;
                    for (int j = 0; j < 3; j++) {
                        weightedSum += fp.inputs[i][j] * fp.weights[j];
                    }
                    double predictedOutput = sigmoid(weightedSum);

                    // 2. Calculate Error
                    double error = fp.outputs[i][0] - predictedOutput;
                    totalError += error * error;

                    // 3. Backpropagation (Update Weights and Bias)
                    double delta = error * sigmoidDerivative(predictedOutput);
                    
                    for (int j = 0; j < 3; j++) {
                        fp.weights[j] += learningRate * delta * fp.inputs[i][j];
                    }
                    fp.bias += learningRate * delta;
                }
                
                if ((epoch + 1) % 100 == 0) {
                    System.out.println("Epoch " + (epoch + 1) + " - Total Error: " + (totalError / fp.inputs.length));
                }
            }

            System.out.println("\nTraining Completed.");
            System.out.println("Final Weights: " + Arrays.toString(fp.weights));
            System.out.println("Final Bias: " + fp.bias);

            // Test on new instance: Instance 5 (Off, Off, Off) -> {0, 0, 0}
            double[] testInput = {0, 0, 0};
            double weightedSum = fp.bias;
            for (int j = 0; j < 3; j++) {
                weightedSum += testInput[j] * fp.weights[j];
            }
            double prediction = sigmoid(weightedSum);
            
            System.out.println("\nTesting Instance 5 (Off, Off, Off):");
            System.out.println("Prediction Score: " + prediction);
            
            String result = prediction >= 0.5 ? "Real" : "Fake";
            System.out.println("Classified as: " + result);
        }
    }
}
