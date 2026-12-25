.class public abstract LU1/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LF1/e;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LU1/m;->a:LJ/Y0;

    return-void
.end method

.method public static final a(Ljava/lang/String;LU1/a;)LU1/n;
    .locals 12

    const-string v0, "mode"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "signals"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const-string v1, "balanced"

    const-string v2, "battery"

    const-string v3, "high"

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    move-object v5, v3

    goto :goto_1

    :sswitch_1
    const-string v0, "low"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :sswitch_2
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    move-object v5, v2

    goto :goto_1

    :sswitch_3
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    :goto_0
    const-string p0, "auto"

    move-object v5, p0

    goto :goto_1

    :cond_2
    move-object v5, v1

    :goto_1
    const/4 p0, 0x3

    const/4 v0, 0x0

    const/4 v4, 0x1

    iget v6, p1, LU1/a;->d:I

    if-lt v6, p0, :cond_3

    move p0, v4

    goto :goto_2

    :cond_3
    move p0, v0

    :goto_2
    const/4 v7, 0x2

    if-lt v6, v7, :cond_4

    move v0, v4

    :cond_4
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    sget-object v7, LU1/o;->g:LU1/o;

    sget-object v8, LU1/o;->e:LU1/o;

    iget v9, p1, LU1/a;->b:F

    iget-boolean v10, p1, LU1/a;->e:Z

    if-nez v4, :cond_a

    if-nez v10, :cond_a

    if-eqz p0, :cond_5

    goto :goto_5

    :cond_5
    sget-object v4, LU1/o;->f:LU1/o;

    if-eqz v0, :cond_7

    :cond_6
    :goto_3
    move-object v11, v4

    goto :goto_6

    :cond_7
    invoke-virtual {v5, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    :goto_4
    move-object v11, v8

    goto :goto_6

    :cond_8
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    goto :goto_3

    :cond_9
    const/high16 v11, 0x42b40000    # 90.0f

    cmpl-float v11, v9, v11

    if-ltz v11, :cond_6

    iget-boolean v11, p1, LU1/a;->f:Z

    if-nez v11, :cond_6

    goto :goto_4

    :cond_a
    :goto_5
    move-object v11, v7

    :goto_6
    float-to-int v4, v9

    const/16 v9, 0x78

    invoke-static {v9, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    const/16 v9, 0x3c

    if-ne v11, v7, :cond_c

    invoke-static {v9, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    :cond_b
    :goto_7
    move v7, v4

    goto :goto_8

    :cond_c
    if-ge v4, v9, :cond_b

    move v4, v9

    goto :goto_7

    :goto_8
    if-eqz v10, :cond_d

    const-string p0, "Battery Saver is on \u2014 reduced glass effects, no high-refresh request"

    :goto_9
    move-object v9, p0

    goto :goto_a

    :cond_d
    if-eqz p0, :cond_e

    sget-object p0, LU1/l;->Companion:LU1/i;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, LU1/i;->a(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "Device is thermally throttled ("

    const-string v1, ") \u2014 visual effects reduced; playback unaffected"

    invoke-static {v0, p0, v1}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_9

    :cond_e
    if-eqz v0, :cond_f

    const-string p0, "Device is warm (Moderate thermal) \u2014 glass effects simplified; playback unaffected"

    goto :goto_9

    :cond_f
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_10

    const-string p0, "Battery saver profile \u2014 flat glass panels, 60 Hz request"

    goto :goto_9

    :cond_10
    invoke-virtual {v5, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    const-string v0, " Hz request"

    if-eqz p0, :cond_11

    const-string p0, "High performance profile \u2014 full glass and "

    invoke-static {p0, v0, v7}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    goto :goto_9

    :cond_11
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_12

    const-string p0, "Balanced profile \u2014 full glass styling at "

    invoke-static {p0, v0, v7}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    goto :goto_9

    :cond_12
    const-string p0, "Auto \u2014 "

    if-ne v11, v8, :cond_13

    const-string v0, " Hz display detected; full glass effects"

    invoke-static {p0, v0, v7}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    goto :goto_9

    :cond_13
    const-string v0, " Hz display; balanced glass effects"

    invoke-static {p0, v0, v7}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    goto :goto_9

    :goto_a
    new-instance p0, LU1/n;

    move-object v4, p0

    move-object v6, v11

    move-object v8, p1

    invoke-direct/range {v4 .. v9}, LU1/n;-><init>(Ljava/lang/String;LU1/o;ILU1/a;Ljava/lang/String;)V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x72ba92f8 -> :sswitch_3
        -0x13be51f3 -> :sswitch_2
        0x1a354 -> :sswitch_1
        0x30dda2 -> :sswitch_0
    .end sparse-switch
.end method
