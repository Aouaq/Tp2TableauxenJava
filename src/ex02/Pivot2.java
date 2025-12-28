package ex02;

public class Pivot2 {

    public static void main(String[] args) {
        int[] t = {2, 4, 3, 5, 6 };
        int n = t.length;
        boolean smallleft=true;
        boolean bigright=true;

        for (int i = 1; i < n; i++) {

            if (i == n - 1){
                break;
            }else {
                if(t[i] > t[i-1] && t[i] < t[i+1]){

                    for (int j = 0; j < i; j++) {
                        if (t[j] > t[i]) {
                            smallleft = false;
                            break;
                        }
                    }

                    for (int j = i + 1; j < n; j++) {
                        if (t[j] < t[i]) {
                            bigright = false;
                            break;
                        }
                    }

                    if (smallleft && bigright) {
                        System.out.println(t[i] + " is a pivot");
                    }
                }

            }

        }
    }

}
