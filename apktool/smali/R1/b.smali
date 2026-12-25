.class public final LR1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR1/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LR1/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LR1/b;->a:LR1/b;

    return-void
.end method


# virtual methods
.method public final a(LG1/s;LP1/j;)LR1/d;
    .locals 1

    new-instance v0, LR1/c;

    invoke-direct {v0, p1, p2}, LR1/c;-><init>(LG1/s;LP1/j;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, LR1/b;

    return p1
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, LR1/b;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
