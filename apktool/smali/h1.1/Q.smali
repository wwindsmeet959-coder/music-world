.class public final Lh1/Q;
.super Lh1/a0;
.source "SourceFile"


# instance fields
.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "finalException"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x7fffffff

    invoke-direct {p0, v0}, Lh1/a0;-><init>(I)V

    iput-object p1, p0, Lh1/Q;->b:Ljava/lang/Throwable;

    return-void
.end method
