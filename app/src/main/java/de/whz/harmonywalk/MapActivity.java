package de.whz.harmonywalk;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private FusedLocationProviderClient fusedLocationClient;
    private LatLng currentLatLng;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Apply saved language before setting content view
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_map);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.map_fragment);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        } else {
            Toast.makeText(this, "Map Fragment not found", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // Set up map locations
        LatLng swan_pond = new LatLng(50.7134450, 12.4904998);//Swan pond (50.7134450, 12.4904998)
        LatLng pirate_ship = new LatLng (50.7157652, 12.4821777);//Pirate ship (50.7157652, 12.4821777)
        LatLng forest_park = new LatLng (50.7393281, 12.4523180);//Forest park (50.7393281, 12.4523180
        LatLng wooden_bridge = new LatLng (50.7077533, 12.5052849);//Wooden bridge (50.7077533, 12.5052849)
        LatLng cathedral = new LatLng (50.7178350, 12.4948622);//Cathedral of St Mary (50.7178350, 12.4948622)
        LatLng robert_monument = new LatLng (50.7180515, 12.4978652);//Robert Schumann Monument (50.7180515, 12.4978652)
        LatLng gewand_house = new LatLng (50.7174108, 12.4981103);//Gewand house (50.7174108, 12.4981103)
        LatLng robert_schumann_house = new LatLng (50.7172985, 12.4961198);
        LatLng zwickau_town_hall = new LatLng (50.7176004, 12.4970803);
        LatLng osterstein_castle = new LatLng (50.7206605, 12.5000757);
        LatLng august_horch_museum = new LatLng (50.7328511, 12.4840803);
        LatLng former_german_house = new LatLng (50.7173673, 12.4959012);
        LatLng grammar_school = new LatLng (50.7291887, 12.4845591);
        LatLng zum_goldnen_anker = new LatLng (50.7180099, 12.4986407);


        mMap.addMarker(new MarkerOptions().position(swan_pond).title("SWAN POND"));
        mMap.addMarker(new MarkerOptions().position(pirate_ship).title("Pirate ship"));
        mMap.addMarker(new MarkerOptions().position(forest_park).title("Forest park"));
        mMap.addMarker(new MarkerOptions().position(wooden_bridge).title("Wooden bridge"));
        mMap.addMarker(new MarkerOptions().position(cathedral).title("Cathedral of St Mary"));
        mMap.addMarker(new MarkerOptions().position(gewand_house).title("Gewand House"));
        mMap.addMarker(new MarkerOptions().position(robert_monument).title("Robert Schumann Monument"));
        mMap.addMarker(new MarkerOptions().position(robert_schumann_house).title("Robert Schumann House"));
        mMap.addMarker(new MarkerOptions().position(zum_goldnen_anker).title("Zum Goldnen Anker"));
        mMap.addMarker(new MarkerOptions().position(grammar_school).title("Grammar School"));
        mMap.addMarker(new MarkerOptions().position(former_german_house).title("Former German House"));
        mMap.addMarker(new MarkerOptions().position(zwickau_town_hall).title("Zwickau Town Hall"));
        mMap.addMarker(new MarkerOptions().position(osterstein_castle).title("Osterstein Castle"));
        mMap.addMarker(new MarkerOptions().position(august_horch_museum).title("August Horch Museum"));

        // Move camera to center of Zwickau
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(swan_pond, 14));

        // Enable location if permission granted
        enableMyLocationIfPermitted();
    }

    private void enableMyLocationIfPermitted() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            if (mMap != null) {
                mMap.setMyLocationEnabled(true);
                getCurrentLocation();
            }
        } else {
            // Request permission
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        }
    }

    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                currentLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                Log.d("currentLatLng", currentLatLng.toString());
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                enableMyLocationIfPermitted();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}