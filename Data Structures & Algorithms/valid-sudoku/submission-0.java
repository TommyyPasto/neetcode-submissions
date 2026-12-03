class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] setsOfRows = new HashSet[9];
        Set<Character>[] setsOfColoumns = new HashSet[9];
        for(int i = 0; i < 9; i++){
            setsOfRows[i] = new HashSet<Character>();
            setsOfColoumns[i] = new HashSet<Character>();
        }

        Set<Character>[][] setsOfSubMatrices = new HashSet[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                setsOfSubMatrices[i][j] = new HashSet<Character>();
            }
        }

        int inSubMatX = 0;
        int inSubMatY = 0;

        for(int i = 0; i < 9; i++){
            
            for(int j = 0; j < 9; j++){
                inSubMatX = i/3;
                inSubMatY = j/3;
                System.out.println("cell: (" + inSubMatX + ", " + inSubMatY +")");

                Character value = board[i][j];
                //System.out.println("cell: (" + i + ", " + j +")");
                if(setsOfRows[i].contains(value) && !value.equals('.')){
                    return false;
                }else{
                    setsOfRows[i].add(value);
                }
                if(setsOfColoumns[j].contains(value) && !value.equals('.')){
                    return false;
                }else{
                    setsOfColoumns[j].add(value);
                }
                if(setsOfSubMatrices[inSubMatX][inSubMatY].contains(value) && !value.equals('.')){
                    return false;
                }else{
                    setsOfSubMatrices[inSubMatX][inSubMatY].add(value);
                }
            }
        }

        return true;
    }
}
