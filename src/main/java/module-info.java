module fr.univartois.butinfo.pacman {
    exports fr.univartois.butinfo.r304.pacman.controller;
    exports fr.univartois.butinfo.r304.pacman.model.animated;
    exports fr.univartois.butinfo.r304.pacman.model.bonus;
    exports fr.univartois.butinfo.r304.pacman.model.ghost;
    exports fr.univartois.butinfo.r304.pacman.model.ghost.state;
    exports fr.univartois.butinfo.r304.pacman.model.level;
    exports fr.univartois.butinfo.r304.pacman.model.map;
    exports fr.univartois.butinfo.r304.pacman.model.map.generator;
    exports fr.univartois.butinfo.r304.pacman.model.pacman;
    exports fr.univartois.butinfo.r304.pacman.model.pacman.state;
    exports fr.univartois.butinfo.r304.pacman.view;

    opens fr.univartois.butinfo.r304.pacman to javafx.fxml, javafx.graphics;
    opens fr.univartois.butinfo.r304.pacman.controller to javafx.fxml;

    requires transitive javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires fr.univartois.dpprocessor;
}
