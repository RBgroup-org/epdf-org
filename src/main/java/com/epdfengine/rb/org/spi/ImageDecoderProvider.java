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
package com.epdfengine.rb.org.spi;

import com.epdfengine.rb.org.io.image.DecodedImage;

/** Decodes image bytes the built-in decoders don't handle (e.g. AVIF/HEIC), or {@code null}. */
@FunctionalInterface
public interface ImageDecoderProvider {
    DecodedImage decode(byte[] data);

    ImageDecoderProvider NONE = data -> null;
}
