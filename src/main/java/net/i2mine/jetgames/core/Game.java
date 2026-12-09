package net.i2mine.jetgames.core;

import com.intellij.openapi.Disposable;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public interface Game extends Disposable {
    @NotNull String getName();
    @NotNull Icon getIcon();
    JComponent createComponent();
}
