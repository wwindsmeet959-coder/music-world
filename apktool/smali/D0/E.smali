.class public final LD0/E;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LC/r;

.field public static final b:LC/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LC/r;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LD0/E;->a:LC/r;

    new-instance v0, LC/r;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LD0/E;->b:LC/r;

    return-void
.end method
