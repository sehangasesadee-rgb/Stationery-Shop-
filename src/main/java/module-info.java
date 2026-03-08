module lk.ijse.nadeetradingcompany {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires net.sf.jasperreports.core;

    //requires net.sf.jasperreports.core;
    
    //requires java.desktop;

    opens lk.ijse.nadeetradingcompany.controller to javafx.fxml;
    opens lk.ijse.nadeetradingcompany.view.tdm to javafx.base;
    opens lk.ijse.nadeetradingcompany.dto to javafx.base;
    
    exports lk.ijse.nadeetradingcompany;
    exports lk.ijse.nadeetradingcompany.controller;
    exports lk.ijse.nadeetradingcompany.dto;
    exports lk.ijse.nadeetradingcompany.view.tdm;
}
