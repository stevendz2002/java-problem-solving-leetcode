package com.steven.algorithms.arrays;

class RemoveElement {
 public int removeElement(int[] nums, int val) {
        
        int cont = 0;
        int tam = nums.length;
        int aux;
        for (int i = 0; i < tam-1; i++) {
            if(nums[i] != val){
                nums[cont] = nums[i];
                cont++;
            }
        }
        
        return cont;
    }
}
