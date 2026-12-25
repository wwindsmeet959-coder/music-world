.class public abstract Ly/W;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lk3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget v0, Ly/V;->k:I

    new-instance v0, Ly/U;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ly/U;-><init>(I)V

    new-instance v1, Lk3/d;

    const/16 v2, 0x9

    invoke-direct {v1, v2, v0}, Lk3/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Ly/W;->a:Lk3/d;

    return-void
.end method
