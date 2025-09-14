package org.example.helpers;


import org.example.dto.FastaFile;
import org.example.dto.Person;
import org.example.enums.ActionEnum;

import javax.swing.*;


public class ProtocolManager {
    public String buildMessage(ActionEnum actionEnum, Person payload) {
        switch (actionEnum) {
            case CREATE_PERSON:
                return buildPersonActionMessage(payload, false, false);
            case UPDATE_PERSON_METADATA:
                return buildPersonActionMessage(payload, true, false);
            case UPDATE_PERSON_GENOME:
                return buildPersonActionMessage(payload, false, true);

            case CONSULT_PERSON_ID:
                return buildActionPersonId(payload, ActionEnum.CONSULT_PERSON_ID);

            case DELETE_PERSON:
                return buildActionPersonId(payload, ActionEnum.DELETE_PERSON);



        }
        return null;

    }


    private String buildPersonActionMessage(Person person, boolean isMetadata, boolean isGenomaUpdate) {
        StringBuilder sb = new StringBuilder();
        //Si no estoy actualizando el genoma voy a crear la persona o actualizar la metadata por lo tanto debo leer estos campos
        if (!isGenomaUpdate) {
            String action = (isMetadata) ? ActionEnum.UPDATE_PERSON_METADATA.toString() : ActionEnum.CREATE_PERSON.toString();
            sb.append(action).append(":");
            sb.append(person.getFullname()).append(":");
            sb.append(person.getDocument()).append(":");
            sb.append(person.getAge()).append(":");
            sb.append(person.getSex()).append(":");
            sb.append(person.getContactEmail()).append(":");
            sb.append(person.getRegistrationDate()).append(":");
            sb.append(person.getClinicalNotes());
        }
        //Si no estoy actualizando el genoma significa que podría estar creando a la persona o actualizando el genoma de la
        // persona y en los dos casos ya sea creacion de persona o actualizacion del genoma
        if (!isMetadata || isGenomaUpdate) {
            String action = (isGenomaUpdate) ? ActionEnum.UPDATE_PERSON_GENOME.toString() : "";
            sb.append(action).append(":");
            if (isGenomaUpdate) {
                sb.append(person.getDocument()).append(":");
            }
            sb.append(person.getGenome().getId()).append(":");
            sb.append(person.getGenome().getContent());
        }


        return sb.toString();


    }

    private String buildActionPersonId(Person person, ActionEnum action) {
        StringBuilder sb = new StringBuilder();
        sb.append(action.toString()).append(":");
        sb.append(person.getDocument());



        return sb.toString();
    }
}











