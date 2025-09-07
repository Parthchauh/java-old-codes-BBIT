class MainStringMethods {
    public static void main(String []args)
    {
        String name="Shashi";
        System.out.println(name.length());
        System.out.println(name.charAt(2));
        System.out.println(name.indexOf('S'));
        System.out.println(name.indexOf('a',name.indexOf('a')+1));
        System.out.println(name.contains("Sha"));
        System.out.println(name.substring(2,4));
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.trim());
        System.out.println(name.format("Name=%s","shashi"));
        System.out.println(name.concat("hi"));
        System.out.println(name.endsWith("hi"));
        System.out.println(name.startsWith("S"));
        System.out.println(name.isEmpty());
        System.out.println(name.equals("Shashi"));
        System.out.println(name.equalsIgnoreCase("SHASHI"));
        System.out.println(name.replace("Shashi","Parth"));
    }
}