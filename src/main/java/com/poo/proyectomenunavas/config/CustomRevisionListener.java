package com.poo.proyectomenunavas.config;

import com.poo.proyectomenunavas.entities.audit.Revision;
import org.hibernate.envers.RevisionListener;

public class CustomRevisionListener implements RevisionListener {

    private static final String DEFAULT_ACTOR = "system";

    @Override
    public void newRevision(Object revisionEntity) {
        final Revision revision = (Revision) revisionEntity;
        String currentActor = System.getProperty("app.audit.actor", DEFAULT_ACTOR);
        revision.setActor(currentActor);
    }
}
