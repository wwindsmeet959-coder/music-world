.class public final Ll1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh1/h;


# instance fields
.field public final a:Lh1/h;


# direct methods
.method public constructor <init>(Lh1/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ll1/d;->a:Lh1/h;

    return-void
.end method


# virtual methods
.method public final a(LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ll1/c;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ll1/c;-><init>(LD2/e;Lu2/d;)V

    iget-object p1, p0, Ll1/d;->a:Lh1/h;

    invoke-interface {p1, v0, p2}, Lh1/h;->a(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b()LT2/f;
    .locals 1

    iget-object v0, p0, Ll1/d;->a:Lh1/h;

    invoke-interface {v0}, Lh1/h;->b()LT2/f;

    move-result-object v0

    return-object v0
.end method
