
***

# Question 3 [20 Marks]

### 1. Setup and Assumptions

*   **Inputs:** $i_1 = 1, i_2 = 1$
*   **Target Output:** 0
*   **Activation Function:** Sigmoid, $S(x) = \frac{1}{1+e^{-x}}$
*   **Learning Rate ($\eta$):** 1.0
*   **Bias:** 0 (Not shown in diagram)
*   **Initial Weights (Based on diagram tracing):**
    *   **Input to Hidden:**
        *   $w_{i1 \to h1} = 0.8$
        *   $w_{i1 \to h2} = 0.4$
        *   $w_{i1 \to h3} = 0.3$
        *   $w_{i2 \to h1} = 0.2$
        *   $w_{i2 \to h2} = 0.9$
        *   $w_{i2 \to h3} = 0.5$
    *   **Hidden to Output:**
        *   $w_{h1 \to out} = 0.3$
        *   $w_{h2 \to out} = 0.5$
        *   $w_{h3 \to out} = 0.9$

---

### 2. Round 1

#### **Step 1: Forward Propagation**

**Calculate Net Input and Output for Hidden Layer:**
*   $net_{h1} = (1 \times 0.8) + (1 \times 0.2) = 1.0$
    *   $out_{h1} = S(1.0) = \frac{1}{1+e^{-1}} \approx 0.7311$
*   $net_{h2} = (1 \times 0.4) + (1 \times 0.9) = 1.3$
    *   $out_{h2} = S(1.3) = \frac{1}{1+e^{-1.3}} \approx 0.7858$
*   $net_{h3} = (1 \times 0.3) + (1 \times 0.5) = 0.8$
    *   $out_{h3} = S(0.8) = \frac{1}{1+e^{-0.8}} \approx 0.6900$

**Calculate Net Input and Output for Output Layer:**
*   $net_{out} = (0.7311 \times 0.3) + (0.7858 \times 0.5) + (0.6900 \times 0.9)$
*   $net_{out} = 0.2193 + 0.3929 + 0.6210 = 1.2332$
*   $Final Output = S(1.2332) = \frac{1}{1+e^{-1.2332}} \approx \mathbf{0.7744}$

#### **Step 2: Calculate Error**
*   $E = \frac{1}{2}(Target - Output)^2$
*   $E = 0.5 \times (0 - 0.7744)^2 = 0.5 \times 0.5997 \approx \mathbf{0.2998}$

#### **Step 3: Backpropagation (Calculate Gradients)**

**Calculate Output Layer Error ($\delta_{out}$):**
*   $\delta_{out} = (Output - Target) \times Output \times (1 - Output)$
*   $\delta_{out} = (0.7744 - 0) \times 0.7744 \times (1 - 0.7744)$
*   $\delta_{out} = 0.7744 \times 0.1747 \approx \mathbf{0.1353}$

**Calculate Hidden Layer Errors ($\delta_{h}$):**
*   $\delta_{h} = out_h(1 - out_h) \times (\delta_{out} \times w_{h \to out})$
*   $\delta_{h1} = 0.7311(1 - 0.7311) \times (0.1353 \times 0.3) = 0.1966 \times 0.0406 \approx \mathbf{0.0080}$
*   $\delta_{h2} = 0.7858(1 - 0.7858) \times (0.1353 \times 0.5) = 0.1683 \times 0.0677 \approx \mathbf{0.0114}$
*   $\delta_{h3} = 0.6900(1 - 0.6900) \times (0.1353 \times 0.9) = 0.2139 \times 0.1218 \approx \mathbf{0.0260}$

#### **Step 4: Update Weights**
*Formula: $w_{new} = w_{old} - (\eta \times \delta \times Input)$*

**Hidden to Output Weights:**
*   $w_{h1 \to out} = 0.3 - (1.0 \times 0.1353 \times 0.7311) = 0.2011$
*   $w_{h2 \to out} = 0.5 - (1.0 \times 0.1353 \times 0.7858) = 0.3937$
*   $w_{h3 \to out} = 0.9 - (1.0 \times 0.1353 \times 0.6900) = 0.8066$

**Input to Hidden Weights:**
*   $w_{i1 \to h1} = 0.8 - (1.0 \times 0.0080 \times 1) = 0.7920$
*   $w_{i2 \to h1} = 0.2 - (1.0 \times 0.0080 \times 1) = 0.1920$
*   $w_{i1 \to h2} = 0.4 - (1.0 \times 0.0114 \times 1) = 0.3886$
*   $w_{i2 \to h2} = 0.9 - (1.0 \times 0.0114 \times 1) = 0.8886$
*   $w_{i1 \to h3} = 0.3 - (1.0 \times 0.0260 \times 1) = 0.2740$
*   $w_{i2 \to h3} = 0.5 - (1.0 \times 0.0260 \times 1) = 0.4740$

---

### 3. Round 2

#### **Step 1: Forward Propagation (New Weights)**

**Calculate Net Input and Output for Hidden Layer:**
*   $net_{h1} = (1 \times 0.7920) + (1 \times 0.1920) = 0.9840$
    *   $out_{h1} = S(0.9840) \approx 0.7279$
*   $net_{h2} = (1 \times 0.3886) + (1 \times 0.8886) = 1.2772$
    *   $out_{h2} = S(1.2772) \approx 0.7820$
*   $net_{h3} = (1 \times 0.2740) + (1 \times 0.4740) = 0.7480$
    *   $out_{h3} = S(0.7480) \approx 0.6787$

**Calculate Net Input and Output for Output Layer:**
*   $net_{out} = (0.7279 \times 0.2011) + (0.7820 \times 0.3937) + (0.6787 \times 0.8066)$
*   $net_{out} = 0.1464 + 0.3079 + 0.5474 = 1.0017$
*   $Final Output = S(1.0017) = \frac{1}{1+e^{-1.0017}} \approx \mathbf{0.7314}$

#### **Step 2: Calculate Error (Round 2)**
*   $E = 0.5 \times (0 - 0.7314)^2$
*   $E = 0.5 \times 0.5350 \approx \mathbf{0.2675}$

### Conclusion
After two rounds of training, the error has decreased from **0.2998** in Round 1 to **0.2675** in Round 2, indicating the weights are adjusting correctly to minimize the error.