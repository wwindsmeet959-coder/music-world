.class public final LQ2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/h;


# instance fields
.field public final d:LD2/c;

.field public final e:Lu2/h;


# direct methods
.method public constructor <init>(Lu2/h;LD2/c;)V
    .locals 1

    const-string v0, "baseKey"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LQ2/r;->d:LD2/c;

    instance-of p2, p1, LQ2/r;

    if-eqz p2, :cond_0

    check-cast p1, LQ2/r;

    iget-object p1, p1, LQ2/r;->e:Lu2/h;

    :cond_0
    iput-object p1, p0, LQ2/r;->e:Lu2/h;

    return-void
.end method
