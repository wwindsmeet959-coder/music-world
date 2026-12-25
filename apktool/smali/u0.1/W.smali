.class public abstract Lu0/W;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu0/V;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lu0/V;

    invoke-direct {v0}, LV/p;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, LV/p;->g:I

    sput-object v0, Lu0/W;->a:Lu0/V;

    return-void
.end method
