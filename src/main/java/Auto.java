public class Auto {

    private String marka;
    private String rsz;
    private int gyartEv;
    private int ar;

    public Auto(String marka, String rsz, int gyartEv, int ar) {
        this.marka = marka;
        this.rsz = rsz;
        this.gyartEv = gyartEv;
        this.ar = ar;
    }

    public String getMarka() {
        return marka;
    }

    public String getRsz() {
        return rsz;
    }

    public int getGyartEv() {
        return gyartEv;
    }

    public int getAr() {
        return ar;
    }

    @Override
    public String toString() {
        return "Auto{" + "marka='" + marka + '\'' + ", rsz='" + rsz + '\'' + ", gyartEv=" + gyartEv + ", ar=" + ar + '}';
    }
}
