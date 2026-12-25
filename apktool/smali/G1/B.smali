.class public abstract LG1/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LF1/e;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LG1/B;->a:LJ/Y0;

    return-void
.end method
