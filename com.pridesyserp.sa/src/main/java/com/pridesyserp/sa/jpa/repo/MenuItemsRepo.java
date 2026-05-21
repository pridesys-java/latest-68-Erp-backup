package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuItemsRepo extends JpaRepository<MenuItems, Long>{}