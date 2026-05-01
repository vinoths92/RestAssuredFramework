package pojo;

public class Geolocation {
	
	private String lat;
	private String lng;
	
	public Geolocation(String lat,String lng) {
		this.lat=lat;
		this.lng=lng;
	}
	
	public String getLattitude() {
		return lat;
	}
	
	public void setLattitude() {
		this.lat=lat;
	}
	
	public String getLongitute() {
		return lng;
	}
	
	public void setLongitude() {
		this.lng=lng;
	}
	
	
	
}
