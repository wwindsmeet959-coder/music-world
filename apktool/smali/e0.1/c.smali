.class public abstract Le0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LP0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LP0/c;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v1}, LP0/c;-><init>(FF)V

    sput-object v0, Le0/c;->a:LP0/c;

    return-void
.end method
