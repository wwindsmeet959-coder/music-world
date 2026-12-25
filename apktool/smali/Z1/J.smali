.class public abstract LZ1/J;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LZ1/H;

.field public static final b:LZ1/I;

.field public static final c:LZ1/I;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZ1/H;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZ1/J;->a:LZ1/H;

    new-instance v0, LZ1/I;

    const/4 v1, -0x1

    invoke-direct {v0, v1}, LZ1/I;-><init>(I)V

    sput-object v0, LZ1/J;->b:LZ1/I;

    new-instance v0, LZ1/I;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZ1/I;-><init>(I)V

    sput-object v0, LZ1/J;->c:LZ1/I;

    return-void
.end method


# virtual methods
.method public abstract a(II)LZ1/J;
.end method

.method public abstract b(JJ)LZ1/J;
.end method

.method public abstract c(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LZ1/J;
.end method

.method public abstract d(ZZ)LZ1/J;
.end method

.method public abstract e(ZZ)LZ1/J;
.end method

.method public abstract f()I
.end method
