.class public final LU1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(I)Ljava/lang/String;
    .locals 1

    if-eqz p0, :cond_5

    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    const/4 v0, 0x5

    if-eq p0, v0, :cond_0

    const-string p0, "Shutdown"

    goto :goto_0

    :cond_0
    const-string p0, "Emergency"

    goto :goto_0

    :cond_1
    const-string p0, "Critical"

    goto :goto_0

    :cond_2
    const-string p0, "Severe"

    goto :goto_0

    :cond_3
    const-string p0, "Moderate"

    goto :goto_0

    :cond_4
    const-string p0, "Light"

    goto :goto_0

    :cond_5
    const-string p0, "None"

    :goto_0
    return-object p0
.end method
