package com.example.demo.service;

import com.example.demo.model.Asset;
import com.example.demo.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    @Autowired
    private AssetRepository repo;

    public Asset createAsset(Asset asset) {
        asset.setIsDeleted(false);
        return repo.save(asset);
    }

    public List<Asset> getAllAssets() {
        return repo.findByIsDeletedFalse();
    }

    public Asset getAssetById(Long id) {
        return repo.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));
    }

    public Asset updateAsset(Long id, Asset updated) {

        Asset asset = getAssetById(id);

        if (updated.getName() != null)
            asset.setName(updated.getName());

        if (updated.getType() != null)
            asset.setType(updated.getType());

        if (updated.getStatus() != null)
            asset.setStatus(updated.getStatus());

        return repo.save(asset);
    }

    public void deleteAsset(Long id) {
        Asset asset = getAssetById(id);
        asset.setIsDeleted(true);
        repo.save(asset);
    }
}