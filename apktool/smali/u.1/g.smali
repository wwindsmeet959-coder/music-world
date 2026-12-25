.class public final Lu/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC/l;


# direct methods
.method public constructor <init>(LD2/c;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LC/l;

    invoke-direct {v0}, LC/l;-><init>()V

    iput-object v0, p0, Lu/g;->a:LC/l;

    invoke-interface {p1, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(ILD2/c;LD2/c;LR/a;)V
    .locals 2

    new-instance v0, LI0/h;

    const/16 v1, 0x10

    invoke-direct {v0, p2, p3, p4, v1}, LI0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p2, p0, Lu/g;->a:LC/l;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-ltz p1, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p3, Lv/h;

    iget p4, p2, LC/l;->e:I

    invoke-direct {p3, p4, p1, v0}, Lv/h;-><init>(IILI0/h;)V

    iget p4, p2, LC/l;->e:I

    add-int/2addr p4, p1

    iput p4, p2, LC/l;->e:I

    iget-object p1, p2, LC/l;->f:Ljava/lang/Object;

    check-cast p1, LL/d;

    invoke-virtual {p1, p3}, LL/d;->c(Ljava/lang/Object;)V

    :goto_0
    return-void

    :cond_1
    const-string p2, "size should be >=0, but was "

    invoke-static {p1, p2}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
