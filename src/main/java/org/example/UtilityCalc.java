package org.example;

public class UtilityCalc {
    public static float getAvgGrades(int[] grades) {
        float sum=0;
        for (int i=0;i<grades.length;i++){
            sum+=grades[i];
        }

        return sum/grades.length;
    }
    public static String[] get5MoreLetter(String[] input) {
        int count = 0;
        for (String s : input) {
            if (s.length() > 5) {
                count++;
            }
        }
        String[] array = new String[count];
        int index = 0;
        for (String s : input) {
            if (s.length() > 5) {
                array[index] = s;
                index++;
            }
        }
                return array;
    }
    public  static void getDotW(int input) {
    switch (input){
            case 1:
                System.out.println("Понедельник");
                break;
                case 2:
                    System.out.println("Вторник");
                    break;
                    case 3:
                        System.out.println("Среда");
                        break;
                        case 4:
                            System.out.println("Четверг");
                            break;
                            case 5:
                                System.out.println("Пятница");
                                break;
                                case 6:
                                    System.out.println("Суббота");
                                    break;
                                    case 7:
                                        System.out.println("Воскресенье");
                                        break;
        }
    }
}
