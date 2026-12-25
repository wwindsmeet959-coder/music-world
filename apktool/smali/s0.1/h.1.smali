.class public abstract Ls0/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Ls0/g;->e:Ls0/g;

    new-instance v1, LR/a;

    const v2, -0x67cddd26

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v0}, LR/a;-><init>(IZLq2/e;)V

    sput-object v1, Ls0/h;->a:LR/a;

    return-void
.end method
