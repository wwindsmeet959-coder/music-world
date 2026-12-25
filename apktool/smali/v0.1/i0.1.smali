.class public final Lv0/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS/k;


# instance fields
.field public final a:Lv0/j0;

.field public final synthetic b:LS/l;


# direct methods
.method public constructor <init>(LS/l;Lv0/j0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lv0/i0;->a:Lv0/j0;

    iput-object p1, p0, Lv0/i0;->b:LS/l;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lv0/i0;->b:LS/l;

    invoke-virtual {v0, p1}, LS/l;->a(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final b(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv0/i0;->b:LS/l;

    invoke-virtual {v0, p1}, LS/l;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final d(Ljava/lang/String;LA/z;)LI0/h;
    .locals 1

    iget-object v0, p0, Lv0/i0;->b:LS/l;

    invoke-virtual {v0, p1, p2}, LS/l;->d(Ljava/lang/String;LA/z;)LI0/h;

    move-result-object p1

    return-object p1
.end method
