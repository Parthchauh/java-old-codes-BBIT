class MainNegNumDemoException extends Exception {
    public String toString() {
        return "NegNumException: Number should be positive and greater than zero...";
    }
}

public class MainNegNumException {
    public static void main(String[] args) 
    {
        try 
        {
            int a = Integer.parseInt(args[0]);
            if (a <= 0) {
                throw new MainNegNumDemoException();
            }
            System.out.println("Number is positive and greater than zero...");
        } 
        catch (ArrayIndexOutOfBoundsException e) 
        {
            System.out.println("Please provide a number as command-line argument.");
        } 
        catch (NumberFormatException e) 
        {
            System.out.println("Invalid input. Please provide a valid integer.");
        } 
        catch (MainNegNumDemoException e) 
        {
            System.out.println(e);
        }
    }
}
