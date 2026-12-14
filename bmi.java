public class bmi {

    public enum BmiCategory {
        UNDERWEIGHT,
        NORMAL,
        OVERWEIGHT,
        OBESE
    }

    public double calculateBmi(double weightKg, double heightCm) {
        if (weightKg < 20.0 || weightKg > 300.0 || heightCm < 100.0 || heightCm > 250.0) {
            throw new IllegalArgumentException("Weight or height out of valid range");
        }
        double heightM = heightCm / 100.0;
        double rawBmi = weightKg / (heightM * heightM);
        return Math.round(rawBmi * 10.0) / 10.0;
    }

    public BmiCategory classify(double bmiValue) {
        if (bmiValue < 18.5) {
            return BmiCategory.UNDERWEIGHT;
        } else if (bmiValue <= 22.9) {
            return BmiCategory.NORMAL;
        } else if (bmiValue <= 24.9) {
            return BmiCategory.OVERWEIGHT;
        } else {
            return BmiCategory.OBESE;
        }
    }
}