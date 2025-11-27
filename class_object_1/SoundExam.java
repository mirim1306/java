package class_object_1;

interface Sound {
    public void SoundUp(int level);
    public void SoundDown(int level);
    public int getLevel();
}
interface AdvancedSound extends Sound{
	public void SoundOff();
}
class TV implements AdvancedSound {
    private int SndLevel;
    public TV() {
        SndLevel=0;
    }
    public void SoundUp(int level) {
        SndLevel+=level;
    }
    public void SoundDown(int level) {
        SndLevel-=level;
        if(SndLevel<0) SndLevel=0;
    }
    public void SoundOff() {
    	SndLevel=0;
    }
    public int getLevel() {
        return SndLevel;
    }
}
class Radio implements AdvancedSound {
    private int SndLevel;
    public Radio() {
        SndLevel=0;
    }
    public void SoundUp(int level) {
        SndLevel+=level;
    }
    public void SoundDown(int level) {
        SndLevel-=level;
        if(SndLevel<0) SndLevel=0;
    }
    public void SoundOff(int level) {
    	SndLevel=0;
    }
    public int getLevel() {
        return SndLevel;
    }
	public void SoundOff() {
		SndLevel=0;
	}
}

public class SoundExam {
    public static void main(String args[]) {
    	AdvancedSound radio = new Radio();
    	AdvancedSound tv = new TV();
        radio.SoundUp(5);
        tv.SoundUp(5);
        System.out.println("라디오 사운드 레벨 : " + radio.getLevel());
        System.out.println("TV 사운드 레벨 : " + tv.getLevel());
        radio.SoundOff();
        tv.SoundOff();
        System.out.println("라디오 사운드 레벨 : " + radio.getLevel());
        System.out.println("TV 사운드 레벨 : " + tv.getLevel());
    }
}
