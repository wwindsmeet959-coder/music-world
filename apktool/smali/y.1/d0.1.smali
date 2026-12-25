.class public final Ly/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# instance fields
.field public final a:LD2/a;


# direct methods
.method public constructor <init>(LD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/d0;->a:LD2/a;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 2

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v0

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result p3

    new-instance p4, Lv/M;

    const/16 v1, 0x9

    invoke-direct {p4, p2, p0, v1}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, v0, p3, p2, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
