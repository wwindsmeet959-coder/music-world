.class public abstract Lm2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# direct methods
.method public static a(Lm2/a;)Landroid/content/Context;
    .locals 0

    invoke-virtual {p0}, Lm2/a;->a()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Ld1/L;->f(Ljava/lang/Object;)V

    return-object p0
.end method
