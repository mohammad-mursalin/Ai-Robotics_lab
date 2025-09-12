import numpy as np, matplotlib.pyplot as plt

# Dataset
x = np.array([1,2,3,4,5,6,7,8,9,10])
y = np.array([55,60,65,70,80,75,85,90,95,100])

# Calculate slope (m) and intercept (b)
n = len(x)
m = (n*np.sum(x*y) - np.sum(x)*np.sum(y)) / (n*np.sum(x**2) - np.sum(x)**2)
b = (np.sum(y) - m*np.sum(x)) / n
print(f"y = {m:.2f}x + {b:.2f}")

# Predictions
y_pred = m*x + b

# Mean Squared Error
mse = np.mean((y - y_pred)**2)
print(f"MSE: {mse:.2f}")

# Plot
plt.scatter(x, y, label="Data points")
plt.plot(x, y_pred, 'r', label="Best-fit line")
plt.legend()
plt.show()

# Prediction for new input
hours = 7.5
print(f"Predicted score for {hours}: {m*hours+b:.2f}")
