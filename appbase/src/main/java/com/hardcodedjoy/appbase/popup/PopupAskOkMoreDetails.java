/*

MIT License

Copyright © 2026 HARDCODED JOY S.R.L. (https://hardcodedjoy.com)

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

*/

package com.hardcodedjoy.appbase.popup;

import com.hardcodedjoy.appbase.R;
import com.hardcodedjoy.appbase.contentview.ContentView;

abstract public class PopupAskOkMoreDetails extends PopupAsk {

    public void onAccept() {};
    abstract public void onMoreDetails();

    public PopupAskOkMoreDetails(String title, String message) {
        super(title, message, R.string.btn_more_details, R.string.btn_ok);

        getBtnNegative().setOnClickListener(view -> {
            ContentView.removePopUp(PopupAskOkMoreDetails.this);
            onAccept();
        });

        enableDismissByOutsideClick();
    }

    public PopupAskOkMoreDetails(int titleStringId, int messageStringId) {
        this(getString(titleStringId), getString(messageStringId));
    }

    public PopupAskOkMoreDetails(String title, int messageStringId) {
        this(title, getString(messageStringId));
    }

    public PopupAskOkMoreDetails(int titleStringId, String message) {
        this(getString(titleStringId), message);
    }

    @Override
    public void onOK() { onMoreDetails(); }
}