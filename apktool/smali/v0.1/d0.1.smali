.class public abstract Lv0/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Lv0/C;->g:Lv0/C;

    new-instance v1, LR/a;

    const v2, -0x68ded66e

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v0}, LR/a;-><init>(IZLq2/e;)V

    sput-object v1, Lv0/d0;->a:LR/a;

    return-void
.end method
