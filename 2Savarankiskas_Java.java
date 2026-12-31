
public class GeoLocation {

    private double lat;
    private double lon;
    private static int numLocations = 0;


    public GeoLocation() {   //random

        this.lat = Math.round((-90 + Math.random() * 180) * 1000000.0) / 1000000.0;

        this.lon = Math.round((-90 + Math.random() * 180) * 1000000.0) / 1000000.0;

        numLocations++;
    }

    public GeoLocation(double lat, double lon) { //intended

        this.lat = lat;
        this.lon = lon;

        numLocations++;
    }

    public GeoLocation(GeoLocation location) { //copy

        this.lat = location.lat + (-0.1 + Math.random() * 0.2);

        this.lon = location.lon + (-0.1 + Math.random() * 0.2);

        numLocations++;
    }




    public static double distance(GeoLocation loc1, GeoLocation loc2) {

    final double EARTH_RADIUS = 6371.0;

    double lat1 = Math.toRadians(loc1.lat);
    double lon1 = Math.toRadians(loc1.lon);

    double lat2 = Math.toRadians(loc2.lat);
    double lon2 = Math.toRadians(loc2.lon);

    double dLat = lat2 - lat1;
    double dLon = lon2 - lon1;

    double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
            + Math.cos(lat1) * Math.cos(lat2)
            * Math.sin(dLon / 2) * Math.sin(dLon / 2);

    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

    double distance = EARTH_RADIUS * c;

    return Math.round(distance * 10.0) / 10.0;
    
}   

    public void print() {
        System.out.println("[" + lat + ", " + lon + "]");
    }


    public static int getNumLocations() {
        return numLocations;
    }





public static void main(String[] args) {

    GeoLocation someLocation = new GeoLocation(); //rand

    GeoLocation vilnius = new GeoLocation(54.683333, 25.283333); //intended

    GeoLocation kaunas = new GeoLocation(54.897222, 23.886111);  //intended

    GeoLocation nearVilnius = new GeoLocation(vilnius); //copy

    someLocation.print();
    vilnius.print();
    nearVilnius.print();

    System.out.println("Number of locations: " + GeoLocation.getNumLocations()); //static output

    System.out.println("From Vilnius to Kaunas: "                 //distance calc
            + GeoLocation.distance(vilnius, kaunas));

    System.out.println("From Vilnius to random location: "
            + GeoLocation.distance(vilnius, someLocation));

    System.out.println("From Vilnius to random neighbour: "
            + GeoLocation.distance(vilnius, nearVilnius));
}}
