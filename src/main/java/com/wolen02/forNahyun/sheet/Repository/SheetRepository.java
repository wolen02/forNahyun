package com.wolen02.forNahyun.sheet.Repository;

import com.google.api.client.auth.oauth2.Credential;

import java.util.List;

public interface SheetRepository {

    List<List<Object>> findAll(Credential credential) throws Exception;
}
