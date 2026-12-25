.class public final Ls0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ls0/L;

.field public static final b:Ls0/L;

.field public static final c:Ls0/L;

.field public static final d:Ls0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ls0/L;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ls0/L;-><init>(I)V

    sput-object v0, Ls0/i;->a:Ls0/L;

    new-instance v0, Ls0/L;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ls0/L;-><init>(I)V

    sput-object v0, Ls0/i;->b:Ls0/L;

    new-instance v0, Ls0/L;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ls0/L;-><init>(I)V

    sput-object v0, Ls0/i;->c:Ls0/L;

    new-instance v0, Ls0/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ls0/i;->d:Ls0/l;

    return-void
.end method
