class Solution {

    public String encode(List<String> strs) {
        // posso codificare la stringa usando dei caratteri speciali, 
        // tuttavia se usassi un carattere specifico non potrei distinguere la stirnga dal divisore
        // devo impostare un pattern, stile ricorsivo, dove ho una base per sapere dove iiziare/aggrapparmi per leggere il resto dela stringa

        // ad esempio: "Hello" "how" "are" "you?"

        //traduco in "5Hello3How3are4you?" così non posso sbagliarmi su dove troverò il separatore

        String string = "";
        for(String str : strs){
            string += Integer.toString(str.length()) + "\\" + str;
        }

        System.out.println("STRINGA: " + string);


        return string;
    }


//String(char[] value, int offset, int count)
    public List<String> decode(String str) {
        List<String> stringList = new ArrayList<>();

        

        char[] arr = str.toCharArray();
        for(int i = 0; i < arr.length; i++){
            String num = "";
            while(arr[i] != '\\'){
                num += Character.toString(arr[i]);
                i++;
            }
            Integer length = Integer.parseInt(num);   
            stringList.add(new String(arr, i+1, length));
            i += length;
        }

        return stringList;
    }
}
