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
    LatLng currentLatLng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_map);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.map_fragment);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        } else {
            Toast.makeText(this, "Map Fragment not found", Toast.LENGTH_SHORT).show();
        }
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        getCurrentLocation();
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        getCurrentLocation();
        LatLng swan_pond = new LatLng(50.7134450, 12.4904998);//Swan pond (50.7134450, 12.4904998)
        LatLng pirate_ship = new LatLng (50.7157652, 12.4821777);//Pirate ship (50.7157652, 12.4821777)
        LatLng forest_park = new LatLng (50.7393281, 12.4523180);//Forest park (50.7393281, 12.4523180
        LatLng wooden_bridge = new LatLng (50.7077533, 12.5052849);//Wooden bridge (50.7077533, 12.5052849)
        LatLng cathedral = new LatLng (50.7178350, 12.4948622);//Cathedral of St Mary (50.7178350, 12.4948622)
        LatLng robert_monument = new LatLng (50.7180515, 12.4978652);//Robert Schumann Monument (50.7180515, 12.4978652)
        LatLng gewand_house = new LatLng (50.7174108, 12.4981103);//Gewand house (50.7174108, 12.4981103)
        mMap.addMarker(new MarkerOptions().position(swan_pond).title("SWAN POND"));
        mMap.addMarker(new MarkerOptions().position(pirate_ship).title("Pirate ship"));
        mMap.addMarker(new MarkerOptions().position(forest_park).title("Forest park"));
        mMap.addMarker(new MarkerOptions().position(wooden_bridge).title("Wooden bridge"));
        mMap.addMarker(new MarkerOptions().position(cathedral).title("Cathedral of St Mary"));
        mMap.addMarker(new MarkerOptions().position(robert_monument).title("Robert Schumann Monument"));
        mMap.addMarker(new MarkerOptions().position(gewand_house).title("Gewand house"));

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(swan_pond, 14));

    }

    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                mMap.setMyLocationEnabled(true);
            } else {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 1001);
            }
        }
        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                currentLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                Log.d("currentLatLng", currentLatLng.toString());
            }
        });
    }
}