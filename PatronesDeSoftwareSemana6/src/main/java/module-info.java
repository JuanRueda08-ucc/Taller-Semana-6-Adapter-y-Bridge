module com.hotel {
    requires javafx.controls;
    requires transitive javafx.graphics;

    opens com.hotel            to javafx.graphics;
    opens com.hotel.ui         to javafx.graphics;

    exports com.hotel;
    exports com.hotel.model;
    exports com.hotel.adapter;
    exports com.hotel.bridge;
    exports com.hotel.factory;
    exports com.hotel.service;
    exports com.hotel.ui;
}
