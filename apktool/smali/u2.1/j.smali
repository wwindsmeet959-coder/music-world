.class public final Lu2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/i;
.implements Ljava/io/Serializable;


# static fields
.field public static final d:Lu2/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lu2/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lu2/j;->d:Lu2/j;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    return-object p1
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final hashCode()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EmptyCoroutineContext"

    return-object v0
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1
.end method
