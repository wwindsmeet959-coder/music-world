.class public abstract LI2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LI2/d;

.field public static final e:LI2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LI2/d;

    invoke-direct {v0}, LI2/e;-><init>()V

    sput-object v0, LI2/e;->d:LI2/d;

    sget-object v0, LA2/a;->a:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LI2/c;

    invoke-direct {v0}, LI2/c;-><init>()V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v0, LJ2/a;

    invoke-direct {v0}, LI2/e;-><init>()V

    :goto_1
    sput-object v0, LI2/e;->e:LI2/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(I)I
.end method

.method public b()I
    .locals 1

    const/high16 v0, 0x100000

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    rsub-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0, v0}, LI2/e;->a(I)I

    move-result v0

    return v0
.end method
