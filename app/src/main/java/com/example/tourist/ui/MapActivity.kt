package com.example.tourist.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tourist.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.CircleOptions
import android.graphics.Color

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Example: Danger Zone (Geo-fence)
        val dangerZone = LatLng(37.421998, -122.084) // Googleplex for demo
        mMap.addMarker(MarkerOptions().position(dangerZone).title("Danger Zone"))
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(dangerZone, 15f))

        mMap.addCircle(
            CircleOptions()
                .center(dangerZone)
                .radius(500.0)
                .strokeColor(Color.RED)
                .fillColor(0x22FF0000)
                .strokeWidth(5f)
        )
    }
}
