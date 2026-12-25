.class public final Lv0/U0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/T0;


# static fields
.field public static final b:LJ/j0;


# instance fields
.field public final a:LJ/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lo0/v;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lo0/v;-><init>(I)V

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    sput-object v0, Lv0/U0;->b:LJ/j0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lv0/U0;->a:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lv0/U0;->a:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method
