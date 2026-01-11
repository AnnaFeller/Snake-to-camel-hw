public class SnakeToCamel {

    public static String convert(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        boolean hasLetter = input.chars().anyMatch(Character::isLetter);
        if (!hasLetter) {
            return input;
        }

        String[] parts = input
                .toLowerCase()
                .split("[_\\s]+");

        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (part.isEmpty()) continue;

            if (result.isEmpty()) {
                result.append(part);
            } else {
                result.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1));
            }
        }

        return result.toString();
    }
}

