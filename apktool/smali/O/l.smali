.class public final LO/l;
.super Lr2/a;
.source "SourceFile"


# instance fields
.field public final d:LO/c;


# direct methods
.method public constructor <init>(LO/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/l;->d:LO/c;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LO/l;->d:LO/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, LO/c;->e:I

    return v0
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LO/l;->d:LO/c;

    invoke-virtual {v0, p1}, Lr2/e;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 7

    new-instance v0, LO/k;

    iget-object v1, p0, LO/l;->d:LO/c;

    const/16 v2, 0x8

    new-array v3, v2, [LO/n;

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    new-instance v5, LO/o;

    const/4 v6, 0x2

    invoke-direct {v5, v6}, LO/o;-><init>(I)V

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    iget-object v1, v1, LO/c;->d:LO/m;

    invoke-direct {v0, v1, v3}, LO/d;-><init>(LO/m;[LO/n;)V

    return-object v0
.end method
