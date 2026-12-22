/*
 * ePDF Engine (epdf-org) — an open-source PDF engine and toolkit.
 * Part of the ePDF Engine project.  Copyright (c) 2026 Rupesh Borse.
 *
 * Licensed under the Apache License, Version 2.0. See LICENSE at the
 * repository root for the full terms.
 *
 * SPDX-License-Identifier: Apache-2.0
 *
 * Original clean-room work: no third-party or copyleft (AGPL/GPL) code.
 * Cryptography is intentionally out of scope for epdf-org.
 *
 * Author: Rupesh Borse
 */
package com.epdfengine.rb.org.ocr;

import java.util.List;

/**
 * Recognises text in a raster image. epdf-org bundles no OCR engine (that pulls heavy native
 * dependencies); a host plugs one in (Tesseract, a cloud OCR) behind this SPI. The default
 * {@link #NONE} returns no words.
 */
@FunctionalInterface
public interface OcrProvider {
    List<OcrWord> recognize(byte[] imageBytes, int width, int height);

    OcrProvider NONE = (imageBytes, width, height) -> List.of();
}
