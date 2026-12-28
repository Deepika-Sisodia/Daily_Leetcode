// Last updated: 12/28/2026, 3:11:55 PM
class Solution {
    public double[] internalAngles(int[] sides) {
        double a = sides[0], b = sides[1], c = sides[2];

        if(a+b<=c || a+c<=b || b+c<=a){
            return new double[0];
        }

        double x = Math.toDegrees(Math.acos((b*b + c*c - a*a)/(2*b*c)));
        double y = Math.toDegrees(Math.acos((a*a + c*c - b*b)/(2*a*c)));
        double z = Math.toDegrees(Math.acos((a*a + b*b - c*c)/(2*a*b)));

        double[] res = {x,y,z};
        
        Arrays.sort(res);

        return res;
    }
}