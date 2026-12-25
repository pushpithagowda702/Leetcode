class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> res =  new ArrayList<>();
        if(turnedOn > 8) return res;
        readBinaryWatch(turnedOn, res, 0, 0, new int[] {1,2,4,8,1,2,4,8,16,32},0);
        return res;
    }

    private void readBinaryWatch(int turnedOn, List<String> res, int hr, int min, int[] leds, int index) {
        if(turnedOn == 0) {
            res.add(hr + ":" + (min < 10 ? "0" : "") + min);
            return;
        }

        for(int i=index; i<leds.length; i++) {
            if(i < 4) {
                if(hr + leds[i] < 12)
                readBinaryWatch(turnedOn-1, res, hr+leds[i], min, leds,i+1);
            } else if(min + leds[i] < 60) {
                readBinaryWatch(turnedOn-1, res, hr, min+leds[i], leds, i+1);
            } else {
                break;
            }
        }
    }
}