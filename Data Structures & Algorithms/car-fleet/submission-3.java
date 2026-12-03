class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        
        Stack<List<Double>> stack = new Stack<>();

        record Car(int pos, int speed) {}

        // 1. Creiamo un array di oggetti Car
        Car[] cars = new Car[position.length];
        for (int i = 0; i < position.length; i++) {
            cars[i] = new Car(position[i], speed[i]);
        }

        // 2. Ordiniamo in base alla posizione
        Arrays.sort(cars, (a, b) -> Integer.compare(a.pos, b.pos));

        for(int i = cars.length-1; i >= 0; i--){
            double time = (target - cars[i].pos);
            time = ((double) time / cars[i].speed);

            //System.out.println("val: " + cars[i].pos);
            

            if(stack.isEmpty()){
                stack.push(new ArrayList<Double>(Arrays.asList(time)));
            }
            else if(time <= stack.peek().get(0)){
                List<Double> tmp = stack.pop();
                tmp.add(time);
                stack.push(tmp);
            }else{
                stack.push(new ArrayList<Double>(Arrays.asList(time)));            
            }
            //System.out.println("stack: " + stack);
        }


        return stack.size();
    }
}
