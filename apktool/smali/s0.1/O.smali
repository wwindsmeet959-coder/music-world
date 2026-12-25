.class public abstract Ls0/O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ls0/e;->g:Ls0/e;

    sget-object v1, LJ/W;->i:LJ/W;

    new-instance v2, LJ/z;

    invoke-direct {v2, v1, v0}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, Ls0/O;->a:LJ/z;

    return-void
.end method
