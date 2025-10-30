package BlueRobe;

public class Stats {
    private final String EQUIPNAME = "파란색 가운 (남)";
    private final String EQUIPTYPE = "한벌옷";
    private Integer str = 0;
    private Integer dex = 0;
    private Integer intel = 0;
    private Integer luk = 0;
    private Integer physicalDef = 30;
    private Integer magicalDef = 0;
    private Integer presentUp = 0;
    private Integer remainUp = 10;


    public Integer getPresentUp() {
        return presentUp;
    }

    public void setPresentUp(Integer presentUp) {
        this.presentUp = presentUp;
    }

    public Integer getStr() {
        return str;
    }

    public void setStr(Integer str) {
        this.str = str;
    }

    public Integer getDex() {
        return dex;
    }

    public void setDex(Integer dex) {
        this.dex = dex;
    }

    public Integer getIntel() {
        return intel;
    }

    public void setIntel(Integer intel) {
        this.intel = intel;
    }

    public Integer getLuk() {
        return luk;
    }

    public void setLuk(Integer luk) {
        this.luk = luk;
    }

    public Integer getPhysicalDef() {
        return physicalDef;
    }

    public void setPhysicalDef(Integer physicalDef) {
        this.physicalDef = physicalDef;
    }

    public Integer getMagicalDef() {
        return magicalDef;
    }

    public void setMagicalDef(Integer magicalDef) {
        this.magicalDef = magicalDef;
    }

    public Integer getRemainUp() {
        return remainUp;
    }

    public void setRemainUp(Integer remainUp) {
        this.remainUp = remainUp;
    }

    public String getEQUIPNAME() {
        return EQUIPNAME;
    }

    public String getEQUIPTYPE() {
        return EQUIPTYPE;
    }

    @Override
    public String toString() {
        return EQUIPNAME +
                (presentUp == 0 ? "" : " +" + presentUp) + "\n" +
                (str == 0 ? "" : "STR : +" + str + "\n") +
                (dex == 0 ? "" : "DEX : +" + dex + "\n") +
                (intel == 0 ? "" : "INT : +" + intel + "\n")  +
                (luk == 0 ? "" : "LUK : +" + luk + "\n") +
                "장비 분류 : " + EQUIPTYPE + "\n" +
                "물리방어력 : " + "+" + physicalDef + "\n" +
                "업그레이드 가능 횟수 : " + remainUp;
    }
}
